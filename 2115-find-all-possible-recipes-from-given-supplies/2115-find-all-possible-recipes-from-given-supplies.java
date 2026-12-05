class Solution {
    public List<String> findAllRecipes(String[] recipes,
            List<List<String>> ingredients, String[] supplies) {

        HashMap<String, List<String>> adj = new HashMap<>();
        HashMap<String, Integer> indeg = new HashMap<>();

        Queue<String> q = new LinkedList<>();
        List<String> ans = new ArrayList<>();

        for (int i = 0; i < recipes.length; i++) {

            String recipe = recipes[i];

            indeg.put(recipe, ingredients.get(i).size());

            for (String it : ingredients.get(i)) {

                adj.putIfAbsent(it, new ArrayList<>());
                adj.get(it).add(recipe);
            }
        }

        for (String s : supplies) {
            q.add(s);
        }

        while (!q.isEmpty()) {

            String node = q.poll();

            if (!adj.containsKey(node)) {
                continue;
            }

            for (String it : adj.get(node)) {

                indeg.put(it, indeg.get(it) - 1);

                if (indeg.get(it) == 0) {
                    ans.add(it);
                    q.add(it);
                }
            }
        }

        return ans;
    }
}