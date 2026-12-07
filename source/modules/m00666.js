module.exports = function f668(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_2 = function fixCurrentParams() { /* body not rendered: F5172 */ };
  closure_3 = function appendQueryAndHash() {
  var arg0, arg1;

  const prop = arg1["#"];
  const result = closure_1.stringifySearchParams(HermesBuiltin.arraySpread({}, arg1, Object.assign({ "#": 0 })));
  let sum = arg0;
  if (result) {
    const _HermesInternal = HermesInternal;
    sum = arg0 + "?" + result;
  }
  let sum1 = sum;
  if (prop) {
    const _HermesInternal2 = HermesInternal;
    sum1 = sum + "#" + prop;
  }
  return sum1;

};
  closure_4 = function appendBaseUrl() { /* body not rendered: F5174 */ };
  closure_5 = function getPathWithConventionsCollapsed() { /* body not rendered: F5175 */ };
  closure_7 = function isDynamicPart() { /* body not rendered: F5176 */ };
  const obj = {};
  Object.defineProperty(obj, "appendBaseUrl", { get: function appendBaseUrl() {

  return closure_4;

}, set: undefined });
  Object.defineProperty(obj, "appendQueryAndHash", { get: function appendQueryAndHash() {

  return closure_3;

}, set: undefined });
  Object.defineProperty(obj, "fixCurrentParams", { get: function fixCurrentParams() {

  return closure_2;

}, set: undefined });
  Object.defineProperty(obj, "getParamName", { get: function getParamName() {

  return closure_6;

}, set: undefined });
  Object.defineProperty(obj, "getPathWithConventionsCollapsed", { get: function getPathWithConventionsCollapsed() {

  return closure_5;

}, set: undefined });
  Object.defineProperty(obj, "isDynamicPart", { get: function isDynamicPart() {

  return closure_7;

}, set: undefined });
  for (const key10028 in obj) {
    let tmp2 = key10028;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10028).get;
    let definePropertyResult1 = defineProperty(exports, key10028, obj1);
    continue;
  }
  closure_0 = require(613);
  closure_1 = require(665);
  closure_6 = function getParamName() { /* body not rendered: F5183 */ };
}
