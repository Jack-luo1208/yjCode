function f9318(arg0, arg1) {
  const tabBarItemStyle = closure_1_0[arg1.key].options.tabBarItemStyle;
  const StyleSheet = closure_2_4().StyleSheet;
  const flatStyles = StyleSheet.flatten(tabBarItemStyle);
  if (flatStyles) {
    if (typeof flatStyles.width === "number") {
      return arg0 + flatStyles.width;
    } else if (typeof flatStyles.maxWidth === "number") {
      return arg0 + flatStyles.maxWidth;
    }
  }
  return arg0 + closure_2_15;
}
