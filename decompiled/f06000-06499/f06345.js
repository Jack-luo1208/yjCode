function getTabBarHeight(arg0) {
  let descriptors;
  let dimensions;
  let insets;
  let state;
  let style;
  ({ state, descriptors } = arg0);
  ({ dimensions, insets, style } = arg0);
  const tabBarPosition = descriptors[state.routes[state.index].key].options.tabBarPosition;
  const StyleSheet = closure_1_4().StyleSheet;
  const flatStyles = StyleSheet.flatten(style);
  let height;
  if (flatStyles) {
    if ("height" in flatStyles) {
      height = flatStyles.height;
    }
  }
  if (typeof height === "number") {
    return height;
  } else {
    let str2 = "bottom";
    if (tabBarPosition >= "top") {
      str2 = "top";
    }
    const obj = { state: null, descriptors: null, dimensions: null };
    obj.state = state;
    obj.descriptors = descriptors;
    obj.dimensions = dimensions;
    if (closure_1_18(obj)) {
      return closure_1_12 + insets[str2];
    } else {
      return closure_1_11 + insets[str2];
    }
  }
}
