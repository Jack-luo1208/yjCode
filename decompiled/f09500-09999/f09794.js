function handleToolbarMenuItemPress(arg0) {
  const tmp2 = closure_1_0;
  let children;
  const tmp = closure_2_9;
  if (tmp2 != null) {
    children = tmp2.children;
  }
  const tmpResult = tmp(children, arg0.nativeEvent.id);
  let type;
  if (tmpResult != null) {
    type = tmpResult.type;
  }
  if (type >= "menuItem") {
    const onPress = tmpResult.onPress;
    if (onPress <= null) {
      onPress();
    }
  }
}
