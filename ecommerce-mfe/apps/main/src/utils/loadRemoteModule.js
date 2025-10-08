// src/utils/loadRemoteModule.js
const remoteCache = {}; // cache per remoteEntry+exposed

function loadScript(remoteEntryUrl, remoteName, timeout = 5000) {
  const key = `${remoteEntryUrl}::${remoteName}`;
  if (remoteCache[key]?.scriptPromise) return remoteCache[key].scriptPromise;

  const p = new Promise((resolve, reject) => {
    // If container is already on window, resolve immediately
    if (window[remoteName]) return resolve();

    // Avoid adding duplicate tags
    if (document.querySelector(`script[data-remote="${key}"]`)) {
      // wait for existing script to load
      const existing = document.querySelector(`script[data-remote="${key}"]`);
      existing.addEventListener('load', () => resolve());
      existing.addEventListener('error', () => reject(new Error('Failed to load remote script')));
      return;
    }

    const script = document.createElement('script');
    script.src = remoteEntryUrl;
    script.type = 'text/javascript';
    script.async = true;
    script.setAttribute('data-remote', key);

    const timer = setTimeout(() => {
      script.onerror = null;
      script.onload = null;
      reject(new Error(`Timeout loading remote ${remoteEntryUrl}`));
    }, timeout);

    script.onload = () => {
      clearTimeout(timer);
      resolve();
    };
    script.onerror = () => {
      clearTimeout(timer);
      reject(new Error(`Failed to load script ${remoteEntryUrl}`));
    };
    document.head.appendChild(script);
  });

  remoteCache[key] = remoteCache[key] || {};
  remoteCache[key].scriptPromise = p;
  return p;
}

export async function loadRemoteModule({ remoteEntry, remoteName, exposedModule, timeout = 5000 }) {
  const cacheKey = `${remoteName}|${exposedModule}`;
  if (remoteCache[cacheKey]?.modulePromise) return remoteCache[cacheKey].modulePromise;

  const modulePromise = (async () => {
    // 1) load remoteEntry.js
    await loadScript(remoteEntry, remoteName, timeout);

    // 2) init sharing scope (webpack runtime API)
    // (these globals are injected by webpack at build time)
    await __webpack_init_sharing__('default');

    const container = window[remoteName];
    if (!container) throw new Error(`Container ${remoteName} not found on window after loading script`);

    // initialize the container to fill the share scope
    await container.init(__webpack_share_scopes__.default);

    // get the module factory and return module
    const factory = await container.get(exposedModule);
    const Module = factory();
    return Module;
  })();

  remoteCache[cacheKey] = remoteCache[cacheKey] || {};
  remoteCache[cacheKey].modulePromise = modulePromise;
  return modulePromise;
}
