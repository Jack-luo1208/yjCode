function commaSeparatedCall() {
  const applyResult = HermesBuiltin.apply(0);
  return "\\(\\s*(" + applyResult.join(")\\s*,\\s*(") + ")\\s*\\)";
}
