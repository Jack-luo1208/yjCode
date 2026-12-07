function seed(arg0, arg1) {
  const self = this;
  const entries = this.entries;
  if (!entries.has(arg0)) {
    const obj = { data: null };
    obj.data = arg1;
    const result = self.set(arg0, obj);
  }
}
