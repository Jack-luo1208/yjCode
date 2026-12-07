module.exports = function f722(global, require, importDefault, importAll, module, exports, dependencyMap) {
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
  closure_5 = function useCurrentRender() {
  var arg0;

  const state = arg0.state;
  const descriptors = arg0.descriptors;
  const useResult = closure_2().use(closure_3.CurrentRenderContext);
  if (useResult) {
    if (state.routes[state.index]) {
      if (closure_4.useIsRouteFocused(undefined)) {
        let options;
        if (descriptors[state.routes[state.index].key] != null) {
          options = tmp3.options;
        }
        useResult.options = options;
      }
    }
  }

};
  const obj = { enumerable: true, get() {

  return closure_5;

} };
  Object.defineProperty(exports, "useCurrentRender", obj);
  closure_3 = require(659);
  closure_4 = require(679);
}
