function callWithSlashSeparator() {
  const applyResult = HermesBuiltin.apply(0);
  const substr = applyResult.slice(0, applyResult.length - 1);
  return "\\(\\s*(" + substr.join(")\\s*,?\\s*(") + ")\\s*/\\s*(" + applyResult[applyResult.length - 1] + ")\\s*\\)";
}
