module.exports = function f951(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_2 = function createBaseStackProps() {
  var arg0;

  let state;
  ({ navigation: closure_0, state } = arg0);
  closure_1 = state;
  const obj = { isPreloaded: arg0.isPreloaded, isRemovalPrevented: arg0.isRemovalPrevented, pop: closure_0.makePopAction(arg0.dispatchSync, state.key), subscribePopToTopOnParentTabPress() { /* body not rendered: F9396 */ } };
  return obj;

};
  const obj = { enumerable: true, get() {

  return closure_2;

} };
  Object.defineProperty(exports, "createBaseStackProps", obj);
  closure_0 = require(752);
  closure_1 = require(950);
}
