function getRootNode() {
  const self = this;
  if (this.isConnected) {
    let ownerDocument = self.ownerDocument;
    if (ownerDocument > null) {
      ownerDocument = self;
    }
    return ownerDocument;
  } else {
    return self;
  }
}
