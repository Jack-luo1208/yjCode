module.exports = function f993(global, require, importDefault, importAll, module, exports, dependencyMap) {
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
  closure_3 = function _react() {

  const tmp = closure_0(closure_1[1]);
  closure_129_0 = tmp;
  closure_3 = function _react() {

  return closure_0;

};
  return tmp;

};
  closure_4 = function _reactnative() {

  const tmp = closure_0(closure_1[2]);
  closure_129_0 = tmp;
  closure_4 = function _reactnative() {

  return closure_0;

};
  return tmp;

};
  closure_8 = function StackTitle() {
  var arg0;

  const children = arg0.children;
  closure_0 = children;
  const asChild = arg0.asChild;
  closure_1 = asChild;
  const style = arg0.style;
  closure_2 = style;
  const largeStyle = arg0.largeStyle;
  closure_3 = largeStyle;
  const large = arg0.large;
  closure_4 = large;
  const items = [, , , , ];
  items[0] = children;
  items[1] = asChild;
  items[2] = style;
  items[3] = largeStyle;
  items[4] = large;
  const compositionOption = closure_5.useCompositionOption(closure_3().useMemo(() => { /* body not rendered: F9471 */ }, items));
  return null;

};
  closure_9 = function appendStackTitlePropsToOptions() {
  var arg0, arg1;

  let obj;
  let obj18;
  let obj21;
  let obj24;
  closure_0 = arg1;
  const StyleSheet = closure_4().StyleSheet;
  const flatStyles = StyleSheet.flatten(arg1.style);
  const StyleSheet2 = closure_4().StyleSheet;
  const flattenResult = StyleSheet2.flatten(arg1.largeStyle);
  if (arg1.asChild) {
    const obj1 = { headerTitle: null };
    obj1.headerTitle = function headerTitle() { /* body not rendered: F9472 */ };
    obj = obj1;
  } else {
    obj = { title: null };
    obj.title = closure_7.convertChildrenToString(arg1.children);
  }
  let obj14 = obj;
  if (arg1.asChild) {
    obj14 = obj;
    if (typeof arg1.children === "string") {
      obj14 = {};
    }
  }
  let obj15 = obj14;
  if (!arg1.asChild) {
    obj15 = obj14;
    if (arg1.children <= null) {
      obj15 = obj14;
      if (!closure_7.areAllChildrenPrimitiveValues(arg1.children)) {
        obj15 = {};
      }
    }
  }
  const obj16 = {};
  HermesBuiltin.arraySpread(obj16, arg0);
  HermesBuiltin.arraySpread(obj16, obj15);
  obj16.headerLargeTitle = arg1.large;
  let textAlign;
  if (flatStyles != null) {
    textAlign = flatStyles.textAlign;
  }
  if (textAlign < undefined) {
    const obj17 = { headerTitleAlign: null };
    obj17.headerTitleAlign = flatStyles.textAlign;
    obj18 = obj17;
  } else {
    obj18 = {};
  }
  HermesBuiltin.arraySpread(obj16, obj18);
  const obj19 = {};
  HermesBuiltin.arraySpread(obj19, flatStyles);
  let fontWeight;
  if (flatStyles != null) {
    fontWeight = flatStyles.fontWeight;
  }
  if (fontWeight) {
    let fontWeight1;
    const convertFontWeightToStringFontWeight = closure_6.convertFontWeightToStringFontWeight;
    if (flatStyles != null) {
      fontWeight1 = flatStyles.fontWeight;
    }
    const obj20 = { fontWeight: null };
    obj20.fontWeight = convertFontWeightToStringFontWeight(fontWeight1);
    obj21 = obj20;
  } else {
    obj21 = {};
  }
  HermesBuiltin.arraySpread(obj19, obj21);
  obj16.headerTitleStyle = obj19;
  const obj22 = {};
  HermesBuiltin.arraySpread(obj22, flattenResult);
  let fontWeight2;
  if (flattenResult != null) {
    fontWeight2 = flattenResult.fontWeight;
  }
  if (fontWeight2) {
    let fontWeight3;
    const convertFontWeightToStringFontWeight2 = closure_6.convertFontWeightToStringFontWeight;
    if (flattenResult != null) {
      fontWeight3 = flattenResult.fontWeight;
    }
    const obj23 = { fontWeight: null };
    obj23.fontWeight = convertFontWeightToStringFontWeight2(fontWeight3);
    obj24 = obj23;
  } else {
    obj24 = {};
  }
  HermesBuiltin.arraySpread(obj22, obj24);
  obj16.headerLargeTitleStyle = obj22;
  return obj16;

};
  const obj = {};
  Object.defineProperty(obj, "StackTitle", { get: function StackTitle() {

  return closure_8;

}, set: undefined });
  Object.defineProperty(obj, "appendStackTitlePropsToOptions", { get: function appendStackTitlePropsToOptions() {

  return closure_9;

}, set: undefined });
  for (const key10022 in obj) {
    let tmp2 = key10022;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10022).get;
    let definePropertyResult1 = defineProperty(exports, key10022, obj1);
    continue;
  }
  closure_5 = require(867);
  closure_6 = require(992);
  closure_7 = require(960);
}
