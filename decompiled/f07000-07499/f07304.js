function info() {
  const _default = closure_1_1.default;
  const applyResult = HermesBuiltin.apply(0);
  return _default.info(applyResult.join("/"));
}
