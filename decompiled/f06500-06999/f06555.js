function convertTextStyleToRNTextStyle(arg0) {
  const StyleSheet = closure_1_2().StyleSheet;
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
}
