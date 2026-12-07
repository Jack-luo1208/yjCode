module.exports = function f336(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  const obj = { enumerable: true, get() {

  return closure_4;

} };
  Object.defineProperty(exports, "default", obj);
  const obj1 = { step0() { /* body not rendered: F3601 */ }, step1() { /* body not rendered: F3602 */ }, linear() { /* body not rendered: F3603 */ }, ease() {
  var arg0;

  let tmp = closure_2;
  if (!tmp) {
    const bezierResult = closure_3.bezier(0.42, 0, 1, 1);
    closure_2 = bezierResult;
    tmp = bezierResult;
  }
  return tmp(arg0);

}, quad() { /* body not rendered: F3605 */ }, cubic() { /* body not rendered: F3606 */ }, poly() { /* body not rendered: F3607 */ }, sin() { /* body not rendered: F3608 */ }, circle() { /* body not rendered: F3609 */ }, exp() { /* body not rendered: F3610 */ }, elastic() { /* body not rendered: F3611 */ }, back() { /* body not rendered: F3612 */ }, bounce() { /* body not rendered: F3613 */ }, bezier() {
  var arg0, arg1, arg2, arg3;

  return closure_0(closure_1[0]).default(arg0, arg1, arg2, arg3);

}, in() { /* body not rendered: F3615 */ }, out() { /* body not rendered: F3616 */ }, inOut() { /* body not rendered: F3617 */ } };
  closure_3 = obj1;
  closure_4 = obj1;
}
