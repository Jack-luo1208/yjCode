function stopPropagation() {
  const nativeEvent = this.nativeEvent;
  if (nativeEvent) {
    if (nativeEvent.stopPropagation) {
      nativeEvent.stopPropagation();
    } else {
      const cancelBubble = nativeEvent.cancelBubble;
      nativeEvent.cancelBubble = true;
    }
    tmp.isPropagationStopped = closure_1_42;
  }
}
