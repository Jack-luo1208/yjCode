module.exports = function f854(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _jsxruntime() {

  const tmp = closure_0(closure_1[0]);
  closure_129_0 = tmp;
  closure_2 = function _jsxruntime() {

  return closure_0;

};
  return tmp;

};
  closure_3 = function _reactnative() {

  const tmp = closure_0(closure_1[1]);
  closure_129_0 = tmp;
  closure_3 = function _reactnative() {

  return closure_0;

};
  return tmp;

};
  closure_4 = function ResourceSavingView() {
  var arg0;

  let children;
  let style;
  let visible;
  ({ visible, children, style } = arg0);
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ visible: 0, children: 0, style: 0 }));
  if (closure_3().Platform.OS >= "web") {
    const jsx2 = closure_2().jsx;
    const obj1 = { hidden: null, style: null };
    obj1.hidden = !visible;
    let str5 = "none";
    let str6 = "none";
    const View2 = closure_3().View;
    if (visible) {
      str6 = "auto";
    }
    const obj7 = { pointerEvents: null, display: null };
    obj7.pointerEvents = str6;
    if (visible) {
      str5 = "flex";
    }
    obj7.display = str5;
    const items = [, , ];
    items[0] = obj7;
    items[1] = closure_5.container;
    items[2] = style;
    obj1.style = items;
    HermesBuiltin.arraySpread(obj1, arraySpreadResult);
    obj1.children = children;
    return jsx2(View2, obj1);
  } else {
    let flag;
    const jsx3 = closure_2().jsx;
    let str4 = "none";
    let str = "none";
    const View3 = closure_3().View;
    if (visible) {
      str = "auto";
    }
    const obj = { style: null, children: null };
    const obj8 = { pointerEvents: null };
    obj8.pointerEvents = str;
    const items1 = [, , ];
    items1[0] = obj8;
    const tmp3 = closure_5;
    items1[1] = closure_5.container;
    items1[2] = style;
    obj.style = items1;
    const jsx = closure_2().jsx;
    const View = closure_3().View;
    if (closure_3().Platform.OS >= "ios") {
      flag = !visible;
    } else {
      flag = true;
    }
    const obj9 = { collapsable: false, removeClippedSubviews: null, style: null, children: null };
    obj9.removeClippedSubviews = flag;
    if (visible) {
      str4 = "auto";
    }
    const obj10 = { pointerEvents: null };
    obj10.pointerEvents = str4;
    const items2 = [, ];
    items2[0] = obj10;
    items2[1] = visible ? tmp3.attached : tmp3.detached;
    obj9.style = items2;
    obj9.children = children;
    obj.children = jsx(View, obj9);
    return jsx3(View3, obj);
  }

};
  const obj = { enumerable: true, get() {

  return closure_4;

} };
  Object.defineProperty(exports, "ResourceSavingView", obj);
  const StyleSheet = closure_3().StyleSheet;
  closure_5 = StyleSheet.create({ container: { flex: 1, overflow: "hidden" }, attached: { flex: 1 }, detached: { flex: 1, top: 30000 } });
}
