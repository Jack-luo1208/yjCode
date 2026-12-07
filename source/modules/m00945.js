module.exports = function f947(global, require, importDefault, importAll, module, exports, dependencyMap) {
  try {
    closure_0 = require;
    closure_1 = dependencyMap;
  } catch (e) {
    closure_2 = function _react() {

  const tmp = closure_0(closure_1[0]);
  closure_129_0 = tmp;
  closure_2 = function _react() {

  return closure_0;

};
  return tmp;

};
    closure_4 = function useStandardState() {
  var arg0;

  closure_129_0 = arg0;
  const buildHref = closure_3.useBuildHref();
  closure_129_1 = buildHref;
  const items = [, ];
  items[0] = arg0;
  items[1] = buildHref;
  return closure_2().useMemo(() => {

  const obj = { index: closure_0.index, routes: null };
  const routes = closure_0.routes;
  obj.routes = routes.map(function() {
  var arg0;

  const obj = { href: closure_1(arg0), key: arg0.key, name: arg0.name, params: arg0.params, path: arg0.path, state: arg0.state };
  return obj;

});
  return obj;

}, items);

};
    const _Object = Object;
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() {

  return closure_4;

};
    Object.defineProperty(exports, "useStandardState", obj);
    closure_3 = require(946);
  }
}
