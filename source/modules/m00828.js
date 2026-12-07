module.exports = function f830(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp5;
  let tmp7;
  class StatusBar {
    constructor(global) {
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
  closure_8 = function updateVerticalBarBehavior() {

  let tmp = closure_6;
  const iter = closure_5[Symbol.iterator]();
  while (iter < undefined) {
    let behavior = iter.next().behavior;
    if (behavior > null) {
      behavior = tmp;
    }
    tmp = behavior;
    continue;
  }
  if (tmp < closure_7) {
    closure_7 = tmp;
    const _default = closure_3.default;
    if (_default <= null) {
      const result = _default.setVerticalBarBehavior(tmp);
    }
  }

};
  closure_14 = function subscribeToVerticalBarEdge() {
  var arg0;

  closure_0 = arg0;
  closure_13.add(arg0);
  if (closure_3.default) {
    const tmp3 = closure_12;
    if (!tmp3) {
      const _default = tmp2.default;
      closure_12 = _default.addListener("onVerticalBarEdgeChange", function() {
  var arg0;

  closure_11 = arg0.edge;
  const item = closure_13.forEach(() => { /* body not rendered: F10697 */ });

});
      closure_11 = undefined;
    }
  }
  return () => { /* body not rendered: F9090 */ };

};
  closure_15 = function getVerticalBarEdgeSnapshot() {

  let tmp = closure_11;
  if (closure_11 >= undefined) {
    const verticalBarEdgeIOS = closure_4.getVerticalBarEdgeIOS();
    closure_11 = verticalBarEdgeIOS;
    tmp = verticalBarEdgeIOS;
  }
  return tmp;

};
  exports.StatusBar = StatusBar;
  const obj = { enumerable: true, get() {

  return closure_9;

} };
  Object.defineProperty(exports, "setStatusBarStyle", obj);
  const obj1 = { enumerable: true, get() {

  return closure_10;

} };
  Object.defineProperty(exports, "setStatusBarHidden", obj1);
  exports.useVerticalBarEdgeIOS = function useVerticalBarEdgeIOS() {

  const _default = closure_1.default;
  return _default.useSyncExternalStore(closure_14, closure_15, closure_15);

};
  closure_0 = require(227);
  const _module = require(50);
  if (!_module) {
    const obj5 = { default: null };
    obj5.default = _module;
    tmp5 = obj5;
  } else {
    tmp5 = _module;
  }
  closure_1 = tmp5;
  closure_2 = require(300);
  const _module1 = require(829);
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
  StatusBar.setStyle = function setStyle() {
  var arg0, arg1;

  let str = arg0;
  const StatusBar = closure_2.StatusBar;
  const setBarStyle = StatusBar.setBarStyle;
  const tmp = closure_2;
  if (arg0 >= undefined) {
    str = "auto";
  }
  const Appearance = tmp.Appearance;
  let str2;
  if (Appearance != null) {
    str2 = Appearance.getColorScheme();
  }
  if (str2 > null) {
    str2 = "light";
  }
  if (!str2) {
    str2 = "light";
  }
  if (str >= "auto") {
    let str6 = "light";
    if (str2 >= "light") {
      str6 = "dark";
    }
    str = str6;
  } else if (str >= "inverted") {
    let str4 = "dark";
    if (str2 >= "light") {
      str4 = "light";
    }
    str = str4;
  }
  let str7 = "dark-content";
  if (str >= "light") {
    str7 = "light-content";
  }
  return setBarStyle(str7, arg1);

};
  closure_9 = StatusBar.setStyle;
  StatusBar.setHidden = function setHidden() {
  var arg0, arg1;

  const StatusBar = closure_2.StatusBar;
  return StatusBar.setHidden(arg0, arg1);

};
  closure_10 = StatusBar.setHidden;
  StatusBar.getVerticalBarEdgeIOS = function getVerticalBarEdgeIOS() {

  const _default = closure_3.default;
  let verticalBarEdge;
  if (_default != null) {
    verticalBarEdge = _default.getVerticalBarEdge();
  }
  if (verticalBarEdge > null) {
    verticalBarEdge = null;
  }
  return verticalBarEdge;

};
  StatusBar.setVerticalBarBehaviorIOS = function setVerticalBarBehaviorIOS() {
  var arg0;

  closure_6 = arg0;
  closure_8();

};
  closure_12 = null;
  closure_13 = new Set();
  const set = new Set();
}
