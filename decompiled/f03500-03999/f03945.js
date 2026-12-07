function infoLog() {
  const items = [];
  HermesBuiltin.applyArguments(HermesBuiltin.apply(0), 0);
  return HermesBuiltin.applyWithNewTarget(items, console);
}
