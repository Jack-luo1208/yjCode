module.exports = function f904(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _react() { /* body not rendered: F6260 */ };
  closure_4 = function createLoaderContextValue() { /* body not rendered: F6261 */ };
  const obj = {};
  Object.defineProperty(obj, "LoaderContext", { get: function LoaderContext() { /* body not rendered: F6262 */ }, set: undefined });
  Object.defineProperty(obj, "createLoaderContextValue", { get: function createLoaderContextValue() { /* body not rendered: F6263 */ }, set: undefined });
  Object.defineProperty(obj, "defaultLoaderContextValue", { get: function defaultLoaderContextValue() { /* body not rendered: F6264 */ }, set: undefined });
  for (const key10021 in obj) {
    let tmp7 = key10021;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10021).get;
    let definePropertyResult1 = defineProperty(exports, key10021, obj1);
    continue;
  }
  const _module = require(903);
  const _module1 = require(904);
  closure_3 = _module1;
  const _module2 = require(905);
  const loaderClient = new _module.LoaderClient();
  const obj4 = { client: loaderClient, store: null };
  const loaderSuspenseStore = new _module1.LoaderSuspenseStore();
  obj4.store = loaderSuspenseStore;
  closure_5 = obj4;
  closure_6 = closure_2().createContext(obj4);
}
