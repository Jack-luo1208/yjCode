module.exports = function f1051(global, require, importDefault, importAll, module, exports, dependencyMap) {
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
  closure_6 = function usePreviewActivationPath() {

  let tmp4;
  const router = closure_4.useRouter();
  closure_0 = router;
  const id = closure_2().useId();
  closure_1 = id;
  closure_2 = closure_2().useRef(0);
  closure_3 = closure_2().useRef(undefined);
  const state = closure_2().useState();
  [tmp4, ] = state;
  closure_5 = closure_2().useEffectEvent(function() { /* body not rendered: F9663 */ });
  const effect = closure_2().useEffect(function() { /* body not rendered: F9664 */ }, []);
  const callback = closure_2().useCallback(() => {

  closure_3.current = undefined;
  closure_4(undefined);

}, []);
  const items = [, ];
  items[0] = id;
  items[1] = router.prefetch;
  const items1 = [, , ];
  items1[0] = tmp4;
  items1[1] = closure_2().useCallback(() => {
  var arg0;

  closure_4(undefined);
  const sum = closure_2.current + 1;
  closure_2.current = sum;
  const combined = "" + closure_1 + ":" + sum;
  closure_3.current = combined;
  closure_0.prefetch(arg0, { __internal__previewId: combined });

}, items);
  items1[2] = callback;
  return items1;

};
  const obj = { enumerable: true, get() {

  return closure_6;

} };
  Object.defineProperty(exports, "usePreviewActivationPath", obj);
  closure_3 = require(874);
  closure_4 = require(996);
  closure_5 = require(1050);
}
