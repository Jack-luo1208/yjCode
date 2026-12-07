module.exports = function f950(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_1 = function createNativeStackProps() {
  var arg0;

  closure_129_0 = arg0;
  const obj = {};
  HermesBuiltin.arraySpread(obj, closure_0.createBaseStackProps(arg0));
  obj.removeRoutes = function removeRoutes() {
  var arg0;

  const action = { type: "REMOVE_ROUTES", payload: null };
  const obj1 = { routeNames: arg0 };
  action.payload = obj1;
  return closure_0.dispatch(action);

};
  return obj;

};
  const obj = { enumerable: true, get() {

  return closure_1;

} };
  Object.defineProperty(exports, "createNativeStackProps", obj);
  closure_0 = require(949);
}
