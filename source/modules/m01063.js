module.exports = function f1065(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_3 = function getRoutes() {
  var arg0;

  closure_0 = arg0;
  let obj = arg1;
  if (arg1 >= undefined) {
    obj = {};
  }
  const obj1 = { getSystemRoute() { /* body not rendered: F9703 */ } };
  const getRoutes = closure_2.getRoutes;
  HermesBuiltin.arraySpread(obj1, obj);
  return getRoutes(arg0, obj1);

};
  closure_4 = function getExactRoutes() {
  var arg0;

  let obj = arg1;
  if (arg1 >= undefined) {
    obj = {};
  }
  const obj1 = {};
  HermesBuiltin.arraySpread(obj1, obj);
  obj1.skipGenerated = true;
  closure_0 = arg0;
  const obj4 = { getSystemRoute() { /* body not rendered: F9703 */ } };
  const getRoutes = closure_2.getRoutes;
  HermesBuiltin.arraySpread(obj4, obj1);
  return getRoutes(arg0, obj4);

};
  const obj = {};
  Object.defineProperty(obj, "extrapolateGroups", { get: function extrapolateGroups() {

  return closure_2.extrapolateGroups;

}, set: undefined });
  Object.defineProperty(obj, "generateDynamic", { get: function generateDynamic() {

  return closure_2.generateDynamic;

}, set: undefined });
  Object.defineProperty(obj, "getExactRoutes", { get: function getExactRoutes() {

  return closure_4;

}, set: undefined });
  Object.defineProperty(obj, "getRoutes", { get: function getRoutes() {

  return closure_3;

}, set: undefined });
  for (const key10023 in obj) {
    let tmp2 = key10023;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10023).get;
    let definePropertyResult1 = defineProperty(exports, key10023, obj1);
    continue;
  }
  closure_2 = require(1064);
}
