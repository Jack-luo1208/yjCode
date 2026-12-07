function extractOffset() {
  let extractOffset;
  let self;
  try {
    self = this;
    extractOffset = this.x.extractOffset;
  } catch (e) {
    extractOffset();
    const y = self.y;
    y.extractOffset();
  }
}
