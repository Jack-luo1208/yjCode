function clear(arg0) {
  const reclaim = this.reclaim;
  reclaim.delete(arg0);
  const entries = this.entries;
  entries.delete(arg0);
}
