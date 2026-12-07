function getOrCreateSource(arg0) {
  const active = this.active;
  let value = active.get(arg0);
  if (!value) {
    const obj = { subscribers: null, controller: null };
    const _Set = Set;
    const self = this;
    const self2 = this;
    const set = new Set();
    obj.subscribers = set;
    const active2 = this.active;
    const result = active2.set(arg0, obj);
    value = obj;
  }
  return value;
}
