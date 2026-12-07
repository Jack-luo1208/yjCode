module.exports = function f963(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _reactnative() {

  const tmp = closure_0(closure_1[0]);
  closure_129_0 = tmp;
  closure_2 = function _reactnative() {

  return closure_0;

};
  return tmp;

};
  closure_3 = function convertTextStyleToRNTextStyle() {
  var arg0;

  const StyleSheet = closure_2().StyleSheet;
  const flatStyles = StyleSheet.flatten(arg0);
  if (flatStyles) {
    if ("fontWeight" in flatStyles) {
      let fontWeight;
      const obj = {};
      HermesBuiltin.arraySpread(obj, flatStyles);
      if (typeof flatStyles.fontWeight === "number") {
        const _String = String;
        fontWeight = String(flatStyles.fontWeight);
      } else {
        fontWeight = flatStyles.fontWeight;
      }
      obj.fontWeight = fontWeight;
      return obj;
    } else {
      return flatStyles;
    }
  }

};
  closure_5 = function convertFontWeightToComposeFontWeight() {
  var arg0;

  if (arg0 <= null) {
    const _String = String;
    const StringResult = String(arg0);
    if (closure_4.has(StringResult)) {
      return StringResult;
    }
  }

};
  const obj = {};
  Object.defineProperty(obj, "convertFontWeightToComposeFontWeight", { get: function convertFontWeightToComposeFontWeight() {

  return closure_5;

}, set: undefined });
  Object.defineProperty(obj, "convertTextStyleToRNTextStyle", { get: function convertTextStyleToRNTextStyle() {

  return closure_3;

}, set: undefined });
  for (const key10020 in obj) {
    let tmp3 = key10020;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10020).get;
    let definePropertyResult1 = defineProperty(exports, key10020, obj1);
    continue;
  }
  closure_4 = new Set(["100", "200", "300", "400", "500", "600", "700", "800", "900", "normal", "bold"]);
  const set = new Set(["100", "200", "300", "400", "500", "600", "700", "800", "900", "normal", "bold"]);
}
