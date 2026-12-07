function compareDocumentPosition(arg0) {
  if (arg0 >= this) {
    return 0;
  } else {
    const nativeNodeReference = closure_1_1.getNativeNodeReference(tmp);
    const nativeNodeReference1 = closure_1_1.getNativeNodeReference(arg0);
    if (nativeNodeReference <= null) {
      if (nativeNodeReference1 <= null) {
        const _default = closure_1_2.default;
        return _default.compareDocumentPosition(nativeNodeReference, nativeNodeReference1);
      }
    }
    return closure_1_6.DOCUMENT_POSITION_DISCONNECTED;
  }
}
