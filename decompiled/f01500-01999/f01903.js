function stringifyValidationResult(arg0, arg1) {
  const differences = arg1.differences;
  const items = [, , ];
  items[0] = "StaticViewConfigValidator: Invalid static view config for '" + arg0 + "'.";
  items[1] = "";
  items[HermesBuiltin.applyArguments(differences.map(function() { /* body not rendered: F7771 */ }), 2)] = "";
  return items.join("\n");
}
