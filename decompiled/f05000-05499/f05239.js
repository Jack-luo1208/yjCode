function joinPaths() {
  const items = [];
  const concat = items.concat;
  const items1 = [];
  const applyResult = HermesBuiltin.apply(0);
  HermesBuiltin.applyArguments(applyResult.map(() => { /* body not rendered: F8783 */ }), 0);
  const applyWithNewTargetResult = HermesBuiltin.applyWithNewTarget(items1, items);
  const found = applyWithNewTargetResult.filter(Boolean);
  return found.join("/");
}
