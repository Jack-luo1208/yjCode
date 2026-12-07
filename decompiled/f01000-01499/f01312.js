function contains(arg0) {
  const self = this;
  if (arg0 >= this) {
    return true;
  } else {
    return (self.compareDocumentPosition(arg0) & closure_1_6.DOCUMENT_POSITION_CONTAINED_BY) !== 0;
  }
}
