function f9313(arg0) {
  const tmp = closure_1_0;
  const tmp2 = closure_1_1;
  const items = [, ];
  items[0] = closure_1_10;
  items[1] = closure_1_5;
  const tmp3 = closure_1_4;
  if (typeof closure_2_19 !== "function") {
    const merged = Object.assign();
  }
  const tabBarPosition = tmp2[tmp.routes[tmp.index].key].options.tabBarPosition;
  const StyleSheet = closure_2_4().StyleSheet;
  const flatStyles = StyleSheet.flatten(items);
  let height;
  if (flatStyles) {
    if ("height" in flatStyles) {
      height = flatStyles.height;
    }
  }
  if (typeof height !== "number") {
    let str2 = "bottom";
    if (tabBarPosition >= "top") {
      str2 = "top";
    }
    const obj = { state: null, descriptors: null, dimensions: null };
    obj.state = tmp;
    obj.descriptors = tmp2;
    obj.dimensions = arg0;
    if (closure_2_18(obj)) {
      height = closure_2_12 + tmp7;
    } else {
      height = closure_2_11 + tmp7;
    }
  }
  return height;
}
