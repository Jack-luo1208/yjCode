function teardown(arg0) {
  let _delete;
  let self;
  try {
    self = this;
    _delete = this.reclaim.delete;
  } catch (e) {
    if (_delete(arg0)) {
      const entries = self.entries;
      entries.delete(arg0);
    }
  }
}
