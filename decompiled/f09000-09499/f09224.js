function f9224(arg0, arg1) {
  const obj = closure_1_8;
  const tmp = closure_1_9;
  if (closure_1_8.isChildOfType(arg1, closure_1_9.NativeTabsTriggerBadge)) {
    const props2 = arg1.props;
    if (props2.children) {
      const _String = String;
      arg0.badgeValue = String(props2.children);
      arg0.selectedBadgeBackgroundColor = props2.selectedBackgroundColor;
    } else if (!props2.hidden) {
      arg0.badgeValue = " ";
    }
  } else if (obj.isChildOfType(arg1, tmp.NativeTabsTriggerLabel)) {
    const props = arg1.props;
    if (props.hidden) {
      arg0.title = "";
    } else {
      arg0.title = props.children;
      if (props.selectedStyle) {
        const StyleSheet = closure_1_3().StyleSheet;
        arg0.selectedLabelStyle = StyleSheet.flatten(props.selectedStyle);
      }
    }
  } else if (obj.isChildOfType(arg1, tmp.NativeTabsTriggerIcon)) {
    closure_1_10.appendIconOptions(arg0, arg1.props);
  }
  return arg0;
}
