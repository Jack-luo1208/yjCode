function getEventTarget(arg0) {
  let scrollableNode = arg0;
  if (typeof arg0 === "object") {
    let getScrollableNode;
    if (arg0 != null) {
      getScrollableNode = arg0.getScrollableNode;
    }
    scrollableNode = arg0;
    if (typeof getScrollableNode === "function") {
      scrollableNode = arg0.getScrollableNode();
    }
  }
  return scrollableNode;
}
