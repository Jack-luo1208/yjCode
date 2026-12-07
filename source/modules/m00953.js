module.exports = function f955(global, require, importDefault, importAll, module, exports, dependencyMap) {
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
  closure_3 = function _reactnative() {

  const tmp = closure_0(closure_1[1]);
  closure_129_0 = tmp;
  closure_3 = function _reactnative() {

  return closure_0;

};
  return tmp;

};
  closure_5 = function StackHeaderComponent() {
  var arg0;

  const children = arg0.children;
  closure_0 = children;
  const hidden = arg0.hidden;
  closure_1 = hidden;
  const asChild = arg0.asChild;
  closure_2 = asChild;
  const transparent = arg0.transparent;
  closure_3 = transparent;
  const blurEffect = arg0.blurEffect;
  closure_4 = blurEffect;
  const style = arg0.style;
  closure_5 = style;
  const largeStyle = arg0.largeStyle;
  closure_6 = largeStyle;
  const items = [, , , , , , ];
  items[0] = children;
  items[1] = hidden;
  items[2] = asChild;
  items[3] = transparent;
  items[4] = blurEffect;
  items[5] = style;
  items[6] = largeStyle;
  const compositionOption = closure_4.useCompositionOption(closure_2().useMemo(function() { /* body not rendered: F9405 */ }, items));
  return null;

};
  closure_6 = function appendStackHeaderPropsToOptions() {
  var arg0, arg1;

  closure_129_0 = arg1;
  const StyleSheet = closure_3().StyleSheet;
  const flatStyles = StyleSheet.flatten(arg1.style);
  const StyleSheet2 = closure_3().StyleSheet;
  const flattenResult = StyleSheet2.flatten(arg1.largeStyle);
  if (arg1.hidden) {
    const obj1 = {};
    HermesBuiltin.arraySpread(obj1, arg0);
    obj1.headerShown = false;
    return obj1;
  } else if (arg1.asChild) {
    const obj8 = {};
    HermesBuiltin.arraySpread(obj8, arg0);
    obj8.header = function header() {

  return closure_0.children;

};
    return obj8;
  } else {
    let backgroundColor;
    if (arg1.children) {
      if (!arg1.asChild) {
        const _console = console;
        console.warn("To render a custom header, set the 'asChild' prop to true on Stack.Header.");
      }
    }
    if (flatStyles != null) {
      backgroundColor = flatStyles.backgroundColor;
    }
    let obj = arg1.transparent === true;
    if (!obj) {
      let tmp8 = arg1.transparent !== false;
      if (tmp8) {
        tmp8 = backgroundColor === "transparent" || tmp7 !== undefined;
        const tmp9 = backgroundColor === "transparent" || tmp7 !== undefined;
      }
      obj = tmp8;
    }
    if (arg1.blurEffect) {
      if (arg1.transparent >= false) {
        const _console2 = console;
        console.warn("Stack.Header: 'blurEffect' requires 'transparent' to be enabled.");
      }
    }
    const obj9 = {};
    HermesBuiltin.arraySpread(obj9, arg0);
    obj9.headerShown = !arg1.hidden;
    obj9.headerBlurEffect = arg1.blurEffect;
    if (obj) {
      obj = { headerTransparent: true };
    }
    HermesBuiltin.arraySpread(obj9, obj);
    const tmp18 = arg1.transparent === false && { headerTransparent: false };
    HermesBuiltin.arraySpread(obj9, tmp18);
    let color;
    if (flatStyles != null) {
      color = flatStyles.color;
    }
    if (color) {
      const obj10 = { headerTintColor: null };
      obj10.headerTintColor = flatStyles.color;
      color = obj10;
    }
    HermesBuiltin.arraySpread(obj9, color);
    let backgroundColor1;
    if (flatStyles != null) {
      backgroundColor1 = flatStyles.backgroundColor;
    }
    const obj11 = { backgroundColor: null };
    obj11.backgroundColor = backgroundColor1;
    obj9.headerStyle = obj11;
    let backgroundColor2;
    if (flattenResult != null) {
      backgroundColor2 = flattenResult.backgroundColor;
    }
    const obj12 = { backgroundColor: null };
    obj12.backgroundColor = backgroundColor2;
    obj9.headerLargeStyle = obj12;
    let shadowColor;
    if (flatStyles != null) {
      shadowColor = flatStyles.shadowColor;
    }
    const tmp29 = shadowColor === "transparent" && { headerShadowVisible: false };
    HermesBuiltin.arraySpread(obj9, tmp29);
    let shadowColor1;
    if (flattenResult != null) {
      shadowColor1 = flattenResult.shadowColor;
    }
    const tmp34 = shadowColor1 === "transparent" && { headerLargeTitleShadowVisible: false };
    HermesBuiltin.arraySpread(obj9, tmp34);
    return obj9;
  }

};
  const obj = {};
  Object.defineProperty(obj, "StackHeaderComponent", { get: function StackHeaderComponent() {

  return closure_5;

}, set: undefined });
  Object.defineProperty(obj, "appendStackHeaderPropsToOptions", { get: function appendStackHeaderPropsToOptions() {

  return closure_6;

}, set: undefined });
  for (const key10021 in obj) {
    let tmp2 = key10021;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10021).get;
    let definePropertyResult1 = defineProperty(exports, key10021, obj1);
    continue;
  }
  closure_4 = require(867);
}
