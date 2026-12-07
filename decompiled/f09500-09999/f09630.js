function onPreviewTapped(arg0) {
  const screenId = arg0.nativeEvent.screenId;
  closure_1_13.current = true;
  closure_1_14.current = screenId;
  if (screenId < undefined) {
    closure_1_3(screenId);
  }
  const tmp3 = closure_2_17;
  if (!tmp3) {
    const obj = { __internal__PreviewKey: null };
    obj.__internal__PreviewKey = screenId;
    closure_1_2.navigate(closure_1_1.href, obj);
  }
}
