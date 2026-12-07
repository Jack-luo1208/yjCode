function revalidate() {
  let tmp3;
  let tmp5;
  const self = this;
  const set = new Set();
  const iter = this.active[Symbol.iterator]();
  const nextResult = iter.next();
  while (iter < undefined) {
    let tmp17 = nextResult;
    [tmp3, tmp5] = nextResult;
    let tmp6 = tmp4;
    if (tmp5.subscribers.size > 0) {
      let tmp12 = tmp2;
      let addResult = set.add(tmp3);
      let tmp14 = tmp4;
      let abortSourceRequestResult = self.abortSourceRequest(tmp5);
      let executeResult = self.execute(tmp3);
    } else {
      let active = self.active;
      let tmp7 = tmp2;
      let deleteResult = active.delete(tmp3);
      let tmp9 = tmp4;
      tmp5.onTeardown = undefined;
      let subscribers = tmp5.subscribers;
      let clearResult = subscribers.clear();
      let abortSourceRequestResult1 = self.abortSourceRequest(tmp5);
    }
    continue;
  }
  return set;
}
