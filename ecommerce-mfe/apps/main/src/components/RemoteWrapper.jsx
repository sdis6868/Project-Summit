import React, { useState, useEffect } from 'react';
import Loader from './Loader';

export default function RemoteWrapper({
  loadRemote,
  fallback: Fallback = null,
  retryDelay = 1000,
  maxRetries = 30,
  componentProps = {},
}) {
  const [RemoteComponent, setRemoteComponent] = useState(null);
  const [hasError, setHasError] = useState(false);

  useEffect(() => {
    let mounted = true;
    let retries = 0;

    const attemptLoad = async () => {
      while (mounted && retries < maxRetries) {
        try {
          const mod = await loadRemote();
          const Component = mod && (mod.default || mod);
          if (typeof Component === 'function') {
            setRemoteComponent(() => Component);
            return;
          } else {
            throw new Error('Invalid component loaded');
          }
        } catch (err) {
          retries += 1;
          if (retries >= maxRetries) {
            setHasError(true);
            return;
          }
          await new Promise((resolve) => setTimeout(resolve, retryDelay));
        }
      }
    };

    attemptLoad();

    return () => {
      mounted = false;
    };
  }, [loadRemote, retryDelay, maxRetries]);

  if (hasError) {
    if (!Fallback) return null;
    return React.isValidElement(Fallback) ? Fallback : <Fallback />;
  }

  if (!RemoteComponent) return <Loader />;

  return <RemoteComponent {...componentProps} />;
}
