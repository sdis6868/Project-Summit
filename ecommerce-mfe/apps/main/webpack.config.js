const path = require("path");
const HtmlWebpackPlugin = require("html-webpack-plugin");
const { ModuleFederationPlugin } = require("webpack").container;

module.exports = {
  entry: "./src/index.js",
  mode: "development",
  devServer: {
    port: 3000,
    historyApiFallback: {
      index: "/index.html",
    }, 
    static: {
      directory: path.join(__dirname, "public"),
    },
    hot: true,
    open: true,
    headers: { "Access-Control-Allow-Origin": "*" },
  },
  output: {
    publicPath: "auto",
    path: path.resolve(__dirname, "dist"),
    filename: "[name].bundle.js",
    clean: true,
  },
  module: {
    rules: [
      {
        test: /\.(js|jsx)$/,
        exclude: /node_modules/,
        use: "babel-loader",
        parser: {
          javascript: {
            exprContextCritical: false,
          },
        },
      },
      {
        test: /\.css$/,
        use: ["style-loader", "css-loader"],
      },
    ],
  },
  resolve: {
    extensions: [".js", ".jsx"],
  },
  plugins: [
    new ModuleFederationPlugin({
      name: "main",
      filename: "remoteEntry.js",
      remotes: {
        homepage_mfe: "homepage_mfe@http://localhost:3001/remoteEntry.js",
        productpage_mfe: "productpage_mfe@http://localhost:3002/remoteEntry.js",
        authpage_mfe: "authpage_mfe@http://localhost:3003/remoteEntry.js",
        aboutpage_mfe: "aboutpage_mfe@http://localhost:3004/remoteEntry.js",
        contactpage_mfe: "contactpage_mfe@http://localhost:3005/remoteEntry.js",
        cartpage_mfe: "cartpage_mfe@http://localhost:3006/remoteEntry.js",
        profilepage_mfe: "profilepage_mfe@http://localhost:3007/remoteEntry.js",
        searchpage_mfe: "searchpage_mfe@http://localhost:3008/remoteEntry.js",
        portalpage_mfe: "portalpage_mfe@http://localhost:3009/remoteEntry.js",
      },
      exposes: {
        "./UserContext": "./src/context/UserContext.js",
      },

      shared: {
        react: { singleton: true, requiredVersion: "18.2.0", eager: false },
        "react-dom": { singleton: true, requiredVersion: "18.2.0", eager: false },
        antd: { singleton: true, requiredVersion: "5.27.4", eager: false },
      },
    }),
    new HtmlWebpackPlugin({
      template: "./public/index.html",
    }),
  ],
};
