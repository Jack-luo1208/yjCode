module.exports = function f966(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _jsxruntime() {

  let first;
  let tmp;
  try {
    first = closure_1[0];
    tmp = closure_0;
  } catch (e) {
    const tmpResult = tmp(first);
    closure_129_0 = tmpResult;
    closure_2 = function _jsxruntime() {

  return closure_0;

};
    return tmpResult;
  }

};
  closure_4 = function AnimatedItemContainer() {
  var arg0;

  let EnterTransition;
  let ExitTransition;
  let children;
  let visible;
  ({ visible, children } = arg0);
  const expoUI = closure_3.requireExpoUI("Stack.Toolbar on Android requires '@expo/ui'. Install it with `npx expo install @expo/ui` and rebuild your app.").expoUI;
  ({ EnterTransition, ExitTransition } = expoUI);
  const AnimatedVisibility = expoUI.AnimatedVisibility;
  const obj = { enterTransition: null, exitTransition: null, visible: null, children: null };
  const jsx = closure_2().jsx;
  const scaleInResult = EnterTransition.scaleIn();
  obj.enterTransition = scaleInResult.plus(EnterTransition.expandIn());
  const scaleOutResult = ExitTransition.scaleOut();
  obj.exitTransition = scaleOutResult.plus(ExitTransition.shrinkOut());
  obj.visible = visible;
  obj.children = children;
  return jsx(AnimatedVisibility, obj);

};
  const obj = { enumerable: true, get() {

  return closure_4;

} };
  Object.defineProperty(exports, "AnimatedItemContainer", obj);
  closure_3 = require(963);
}
