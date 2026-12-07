module.exports = function f703(global, require, importDefault, importAll, module, exports, dependencyMap) {
  exports.useDOMImperativeHandle = function useDOMImperativeHandle() {
  var arg0, arg1, arg2;

  closure_0 = arg1;
  let tmp2 = !closure_2.hasWebViewBridge();
  const hasWebViewBridgeResult = closure_2.hasWebViewBridge();
  if (tmp2) {
    const _window = window;
    tmp2 = typeof window.$$EXPO_INITIAL_PROPS === "undefined";
  }
  closure_1 = tmp2;
  const obj = closure_0;
  let items = arg2;
  const useCallback = closure_0.useCallback;
  if (arg2 > null) {
    items = [];
  }
  let callback = useCallback(function() { /* body not rendered: F8866 */ }, items);
  const useImperativeHandle = obj.useImperativeHandle;
  if (tmp2) {
    callback = arg1;
  }
  const imperativeHandle = useImperativeHandle(arg0, callback, arg2);
  const effect = obj.useEffect(() => { /* body not rendered: F8867 */ }, arg2);

};
  closure_0 = require(50);
  closure_1 = require(702);
  closure_2 = require(703);
}
