import my_state from "../components/my_state";
export function recordAnswer(stateInstance, isCorrect) {
    if(!stateInstance) {
        return { score: 0, count: 0};
    }
    
    stateInstance.my_count = (stateInstance.my_count || 0) + 1;
    if (isCorrect) {
        stateInstance.increment();
    }

    return {
        score: stateInstance.getScore(),
        count: stateInstance.my_count,
    };
}
//resetting score and counting on the state instance
export function resetQuizState(stateInstance = my_state) {
    if (!stateInstance) return;
    stateInstance.setScore(0);
    stateInstance.my_count = 0;
}
//computing percentage

export function calculatePercentage(score, totalQuestions) {
    if (!totalQuestions || totalQuestions <= 0) {
        return 0;
    }
    return Math.round((score / totalQuestions) * 100);
}