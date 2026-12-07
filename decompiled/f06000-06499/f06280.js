function set(arg0, arg1) {
  const reclaim = this.reclaim;
  reclaim.delete(arg0);
  const entries = this.entries;
  const result = entries.set(arg0, arg1);
}
