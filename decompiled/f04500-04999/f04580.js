function retain() {
  const self = this;
  closure_0 = this;
  if (this.disposed) {
    const _Error = Error;
    const self2 = this;
    const self3 = this;
    const error = new Error("Cannot reuse a released shared object. Remount the component to create a new one.");
    throw error;
  } else {
    self.retainCount = self.retainCount + 1;
    return () => { /* body not rendered: F8532 */ };
  }
}
