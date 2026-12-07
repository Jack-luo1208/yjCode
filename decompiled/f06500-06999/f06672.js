function appendStackTitlePropsToOptions(arg0, arg1) {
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
}
