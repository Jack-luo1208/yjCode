module.exports = function f523(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_3 = function useColorScheme() {

  return closure_1.useSyncExternalStore(closure_2, closure_0.getColorScheme);

};
  const obj = { enumerable: true, get() {

  return closure_3;

} };
  Object.defineProperty(exports, "default", obj);
  closure_0 = require(273);
  closure_1 = require(50);
  closure_2 = function subscribe() {
  var arg0;

  closure_129_0 = closure_0.addChangeListener(arg0);
  return function() {

  return closure_0.remove();

};

};
}
