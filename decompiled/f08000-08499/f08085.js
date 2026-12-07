function onClick(arg0) {
  let hasOwnPropertyResult;
  if (arg0 != null) {
    const nativeEvent = arg0.nativeEvent;
    if (nativeEvent != null) {
      const hasOwnProperty = nativeEvent.hasOwnProperty;
      if (hasOwnProperty != null) {
        hasOwnPropertyResult = hasOwnProperty("pointerType");
      }
    }
  }
  if (!hasOwnPropertyResult) {
    let currentTarget;
    if (arg0 != null) {
      currentTarget = arg0.currentTarget;
    }
    let target;
    if (arg0 != null) {
      target = arg0.target;
    }
    if (currentTarget < target) {
      if (arg0 <= null) {
        arg0.stopPropagation();
      }
    } else {
      const onPress = closure_1_2._config.onPress;
      if (onPress <= null) {
        if (tmp5 < true) {
          onPress(arg0);
        }
      }
    }
  }
}
