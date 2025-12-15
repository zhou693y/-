// initial state
// shape: [{ collapseMenu }]
const state = () => ({
    collapseMenu:false
})
// getters
const getters = {
    isMenuCollapsed: function (state) {
        return state.collapseMenu
    },
}
// actions
const actions = {
  
}
// mutations
const mutations = {
    collapseMenu(state) {
        state.collapseMenu = true;
    },
    expandMenu(state) {
        state.collapseMenu = false;
    },
    toggleMenu(state) {
        state.collapseMenu = !state.collapseMenu;
    },
}

export default {
  namespaced: true,
  state,
  getters,
  actions,
  mutations
}