function disconnect() {
  const self = this;
  const _observationTargets = this._observationTargets;
  const keys = _observationTargets.keys();
  const tmp2 = keys[Symbol.iterator]();
  while (tmp2 < undefined) {
    let unobserveResult = self.unobserve(tmp3);
    continue;
  }
}
