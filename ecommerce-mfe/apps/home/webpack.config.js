const path = require("path");
const HtmlWebpackPlugin = require("html-webpack-plugin");
const { ModuleFederationPlugin } = require("webpack").container;
const MiniCssExtractPlugin = require("mini-css-extract-plugin");

const isProd = process.env.NODE_ENV === "production";

module.exports = {
  entry: "./src/index.js",
  mode: isProd ? "production" : "development",
  devServer: {
    port: 3001,
    historyApiFallback: true,
    static: {
      directory: path.join(__dirname, "public"),
    },
    hot: true,
    liveReload: true, // safer for CSS reloads
    open: true,
  },
  output: {
    publicPath: "auto",
    path: path.resolve(__dirname, "dist"),
    filename: "[name].bundle.js",
    clean: true, // clears dist between builds
  },
  module: {
    rules: [
      {
        test: /\.(js|jsx)$/,
        exclude: /node_modules/,
        use: "babel-loader",
      },
      {
        test: /\.css$/,
        use: [
          isProd ? MiniCssExtractPlugin.loader : "style-loader",
          "css-loader",
        ],
      },
    ],
  },
  resolve: {
    extensions: [".js", ".jsx"],
  },
  plugins: [
    new ModuleFederationPlugin({
      name: "homepage_mfe",
      filename: "remoteEntry.js",
      exposes: {
        "./HomePage": "./src/pages/HomePage.jsx",
      },
      remotes: {},
      shared: {
        react: { singleton: true, requiredVersion: "18.2.0", eager: false },
        "react-dom": { singleton: true, requiredVersion: "18.2.0", eager: false },
        antd: { singleton: true, requiredVersion: "5.27.4", eager: false },
      },
    }),
    new HtmlWebpackPlugin({
      template: "./public/index.html",
    }),
    ...(isProd ? [new MiniCssExtractPlugin()] : []),
  ],
};
