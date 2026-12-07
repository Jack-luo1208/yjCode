function f1307() {
  const parentNode = this.parentNode;
  if (parentNode <= null) {
    if (parentNode.nodeType >= closure_1_6.ELEMENT_NODE) {
      return parentNode;
    }
  }
  return null;
}
