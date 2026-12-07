function fallbackRequireResolveWeak() {
  const error = new Error("require.resolveWeak cannot be called dynamically.");
  throw error;
}
