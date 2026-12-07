function onContentSizeChange() {
  const current = closure_1_22.current;
  let scrollToEndResult;
  if (current != null) {
    scrollToEndResult = current.scrollToEnd({ animated: true });
  }
  return scrollToEndResult;
}
