function f830(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  let tmp5;
  let tmp7;
  class StatusBar {
    constructor(arg0) {
      style = global.style;
      closure_0 = style;
      ({ hideTransitionAnimation, verticalBarBehaviorIOS } = global);
      closure_1 = verticalBarBehaviorIOS;
      closure_2 = undefined;
      closure_3 = undefined;
      ({ animated, hidden } = global);
      tmp = closure_2;
      colorScheme = closure_2.useColorScheme();
      closure_2 = colorScheme;
      tmp3 = closure_1;
      _default = closure_1.default;
      items = [, ];
      items[0] = style;
      items[1] = colorScheme;
      _default2 = tmp3.default;
      memo = _default.useMemo(function() { /* body not rendered: F9086 */ }, items);
      closure_3 = _default2.useRef({});
      _default3 = tmp3.default;
      effect = _default3.useEffect(() => { /* body not rendered: F9087 */ }, []);
      _default4 = tmp3.default;
      items1 = [];
      items1[0] = verticalBarBehaviorIOS;
      effect1 = _default4.useEffect(function() { /* body not rendered: F9088 */ }, items1);
      obj = { animated, hidden, barStyle: memo, showHideTransition: null };
      tmp7 = undefined;
      jsx = closure_0.jsx;
      StatusBar = tmp.StatusBar;
      if (hideTransitionAnimation < "none") {
        tmp7 = hideTransitionAnimation;
      }
      obj.showHideTransition = tmp7;
      return jsx(StatusBar, obj);
    }
  }
  closure_4 = StatusBar;
  closure_8 = function updateVerticalBarBehavior() { /* body not rendered: F5922 */ };
  closure_14 = function subscribeToVerticalBarEdge() { /* body not rendered: F5924 */ };
  closure_15 = function getVerticalBarEdgeSnapshot() { /* body not rendered: F5925 */ };
  exports.StatusBar = StatusBar;
  const obj = { enumerable: true, get() { /* body not rendered: F5926 */ } };
  Object.defineProperty(exports, "setStatusBarStyle", obj);
  const obj1 = { enumerable: true, get() { /* body not rendered: F5927 */ } };
  Object.defineProperty(exports, "setStatusBarHidden", obj1);
  exports.useVerticalBarEdgeIOS = function useVerticalBarEdgeIOS() { /* body not rendered: F5923 */ };
  closure_0 = require(dependencyMap[0]);
  const _module = require(dependencyMap[1]);
  if (!_module) {
    const obj5 = { default: null };
    obj5.default = _module;
    tmp5 = obj5;
  } else {
    tmp5 = _module;
  }
  closure_1 = tmp5;
  closure_2 = require(dependencyMap[2]);
  const _module1 = require(dependencyMap[3]);
  if (!_module1) {
    const obj6 = { default: null };
    obj6.default = _module1;
    tmp7 = obj6;
  } else {
    tmp7 = _module1;
  }
  closure_3 = tmp7;
  closure_5 = [];
  closure_6 = "automatic";
  closure_7 = "automatic";
  StatusBar.setStyle = function setStyle() { /* body not rendered: F5928 */ };
  closure_9 = StatusBar.setStyle;
  StatusBar.setHidden = function setHidden() { /* body not rendered: F5929 */ };
  closure_10 = StatusBar.setHidden;
  StatusBar.getVerticalBarEdgeIOS = function getVerticalBarEdgeIOS() { /* body not rendered: F5930 */ };
  StatusBar.setVerticalBarBehaviorIOS = function setVerticalBarBehaviorIOS() { /* body not rendered: F5931 */ };
  closure_12 = null;
  closure_13 = new Set();
  const set = new Set();
}
