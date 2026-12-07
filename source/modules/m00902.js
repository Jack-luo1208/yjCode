module.exports = function f904(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _react() {

  const tmp = closure_0(closure_1[0]);
  closure_129_0 = tmp;
  closure_2 = function _react() {

  return closure_0;

};
  return tmp;

};
  closure_4 = function createLoaderContextValue() {
  var arg0;

  const obj = { client: arg0, store: null };
  const loaderSuspenseStore = new closure_3.LoaderSuspenseStore();
  obj.store = loaderSuspenseStore;
  return obj;

};
  const obj = {};
  Object.defineProperty(obj, "LoaderContext", { get: function LoaderContext() {

  return closure_6;

}, set: undefined });
  Object.defineProperty(obj, "createLoaderContextValue", { get: function createLoaderContextValue() {

  return closure_4;

}, set: undefined });
  Object.defineProperty(obj, "defaultLoaderContextValue", { get: function defaultLoaderContextValue() {

  return closure_5;

}, set: undefined });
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
