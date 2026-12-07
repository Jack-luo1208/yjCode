function errorOnLegacyMethodUse(arg0) {
  const combined = "Method " + arg0 + " imported from \"expo-file-system\" is deprecated.\nYou can migrate to the new filesystem API using \"File\" and \"Directory\" classes or import the legacy API from \"expo-file-system/legacy\".\nAPI reference and examples are available in the filesystem docs: https://docs.expo.dev/versions/v54.0.0/sdk/filesystem/";
  console.warn(combined);
  const error = new Error(combined);
  return error;
}
